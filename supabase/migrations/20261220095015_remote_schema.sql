ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON SEQUENCES FROM "anon";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON SEQUENCES FROM "authenticated";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON SEQUENCES FROM "service_role";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON FUNCTIONS FROM "anon";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON FUNCTIONS FROM "authenticated";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON FUNCTIONS FROM "service_role";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON TABLES FROM "anon";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON TABLES FROM "authenticated";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" REVOKE ALL ON TABLES FROM "service_role";

CREATE SEQUENCE "public"."account_id_seq" AS integer INCREMENT BY 1 MINVALUE 1 MAXVALUE 2147483647 START WITH 1 CACHE 1 NO CYCLE;

REVOKE ALL ON SEQUENCE "public"."account_id_seq" FROM "anon", "authenticated", "service_role";

CREATE SEQUENCE "public"."gen_account_number" AS bigint INCREMENT BY 1 MINVALUE 1 MAXVALUE 9223372036854775807 START WITH 1000000001 CACHE 1 NO CYCLE;

REVOKE ALL ON SEQUENCE "public"."gen_account_number" FROM "anon", "authenticated", "service_role";

CREATE SEQUENCE "public"."users_id_seq" AS integer INCREMENT BY 1 MINVALUE 1 MAXVALUE 2147483647 START WITH 1 CACHE 1 NO CYCLE;

REVOKE ALL ON SEQUENCE "public"."users_id_seq" FROM "anon", "authenticated", "service_role";

CREATE TABLE "public"."account" (
  "id"              integer                     NOT NULL DEFAULT nextval('public.account_id_seq'::regclass),
  "user_id"         integer                     NOT NULL,
  "account_number"  bigint                      DEFAULT nextval('public.gen_account_number'::regclass),
  "type"            text                        NOT NULL,
  "initial_balance" numeric(10,2)               DEFAULT 500.0,
  "created_at"      timestamp without time zone DEFAULT now(),
  CONSTRAINT "account_account_number_key" UNIQUE (account_number),
  CONSTRAINT "account_pkey" PRIMARY KEY (id),
  CONSTRAINT "account_type_check" CHECK ((type = ANY (ARRAY['savings'::text, 'current'::text])))
);

ALTER TABLE "public"."account"
  ENABLE ROW LEVEL SECURITY;

CREATE TABLE "public"."transaction" (
  "id"               uuid                        NOT NULL DEFAULT gen_random_uuid(),
  "from_account"     integer,
  "to_account"       integer,
  "amount"           numeric(10,2)               NOT NULL,
  "transaction_type" text                        NOT NULL,
  "transaction_at"   timestamp without time zone DEFAULT now(),
  CONSTRAINT "transaction_amount_check" CHECK ((amount > (0)::numeric)),
  CONSTRAINT "transaction_pkey" PRIMARY KEY (id),
  CONSTRAINT "transaction_transaction_type_check" CHECK ((transaction_type = ANY (ARRAY['withdraw'::text, 'deposit'::text, 'transfer'::text])))
);

ALTER TABLE "public"."transaction"
  ENABLE ROW LEVEL SECURITY;

CREATE TABLE "public"."users" (
  "id"          integer NOT NULL DEFAULT nextval('public.users_id_seq'::regclass),
  "name"        text    NOT NULL,
  "age"         integer,
  "phonenumber" bigint  NOT NULL,
  CONSTRAINT "users_age_check" CHECK ((age >= 18)),
  CONSTRAINT "users_phonenumber_key" UNIQUE (phonenumber),
  CONSTRAINT "users_pkey" PRIMARY KEY (id)
);

ALTER TABLE "public"."users"
  ENABLE ROW LEVEL SECURITY;

ALTER SEQUENCE "public"."account_id_seq" OWNED BY "public"."account"."id";

ALTER SEQUENCE "public"."users_id_seq" OWNED BY "public"."users"."id";

ALTER TABLE "public"."account"
  ADD CONSTRAINT "account_user_id_fkey" FOREIGN KEY (user_id) REFERENCES public.users(id) ON DELETE CASCADE;

ALTER TABLE "public"."transaction"
  ADD CONSTRAINT "transaction_from_account_fkey" FOREIGN KEY (from_account) REFERENCES public.users(id) ON DELETE CASCADE;

ALTER TABLE "public"."transaction"
  ADD CONSTRAINT "transaction_to_account_fkey" FOREIGN KEY (to_account) REFERENCES public.users(id) ON DELETE CASCADE;

REVOKE ALL ON TABLE "public"."account" FROM "anon";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."account" TO "anon";

REVOKE ALL ON TABLE "public"."account" FROM "authenticated";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."account" TO "authenticated";

REVOKE ALL ON TABLE "public"."account" FROM "postgres";

GRANT DELETE, INSERT, MAINTAIN, REFERENCES, SELECT, TRIGGER, TRUNCATE, UPDATE ON TABLE "public"."account" TO "postgres";

REVOKE ALL ON TABLE "public"."account" FROM "service_role";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."account" TO "service_role";

REVOKE ALL ON TABLE "public"."transaction" FROM "anon";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."transaction" TO "anon";

REVOKE ALL ON TABLE "public"."transaction" FROM "authenticated";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."transaction" TO "authenticated";

REVOKE ALL ON TABLE "public"."transaction" FROM "postgres";

GRANT DELETE, INSERT, MAINTAIN, REFERENCES, SELECT, TRIGGER, TRUNCATE, UPDATE ON TABLE "public"."transaction" TO "postgres";

REVOKE ALL ON TABLE "public"."transaction" FROM "service_role";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."transaction" TO "service_role";

REVOKE ALL ON TABLE "public"."users" FROM "anon";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."users" TO "anon";

REVOKE ALL ON TABLE "public"."users" FROM "authenticated";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."users" TO "authenticated";

REVOKE ALL ON TABLE "public"."users" FROM "postgres";

GRANT DELETE, INSERT, MAINTAIN, REFERENCES, SELECT, TRIGGER, TRUNCATE, UPDATE ON TABLE "public"."users" TO "postgres";

REVOKE ALL ON TABLE "public"."users" FROM "service_role";

GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLE "public"."users" TO "service_role";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLES TO "anon";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLES TO "authenticated";

ALTER DEFAULT PRIVILEGES FOR ROLE "postgres" IN SCHEMA "public" GRANT MAINTAIN, REFERENCES, TRIGGER, TRUNCATE ON TABLES TO "service_role";

