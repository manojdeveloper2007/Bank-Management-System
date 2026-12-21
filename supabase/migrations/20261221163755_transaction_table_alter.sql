-- 1. Drop existing foreign keys
ALTER TABLE transaction
DROP CONSTRAINT transaction_from_account_fkey;

ALTER TABLE transaction
DROP CONSTRAINT transaction_to_account_fkey;


-- 2. Add foreign keys referencing account(id)
ALTER TABLE transaction
ADD CONSTRAINT fk_from_account
FOREIGN KEY (from_account)
REFERENCES account(id)
ON DELETE CASCADE;

ALTER TABLE transaction
ADD CONSTRAINT fk_to_account
FOREIGN KEY (to_account)
REFERENCES account(id)
ON DELETE CASCADE;