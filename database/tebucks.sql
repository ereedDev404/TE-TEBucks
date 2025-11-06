
--BEGIN TRANSACTION;

--DROP TABLE IF EXISTS tebucks_user;
--DROP SEQUENCE IF EXISTS seq_user_id;


--CREATE SEQUENCE seq_user_id
--  INCREMENT BY 1
--  START WITH 1001
--  NO MAXVALUE;

--CREATE TABLE tebucks_user (
--	user_id int NOT NULL DEFAULT nextval('seq_user_id'),
--	username varchar(50) UNIQUE NOT NULL,
--	password_hash varchar(200) NOT NULL,
--    first_name VARCHAR(50),
--    last_name VARCHAR(50),
  --  email VARCHAR(50),
--	role varchar(20),
--	CONSTRAINT PK_tebucks_user PRIMARY KEY (user_id),
--	CONSTRAINT UQ_username UNIQUE (username)
--);

--COMMIT;


    ----secondhalf----

    BEGIN;

    DROP TABLE IF EXISTS public.transfers CASCADE;
    DROP TABLE IF EXISTS public.account CASCADE;
    DROP TABLE IF EXISTS public.tebucks_user CASCADE;

    DROP SEQUENCE IF EXISTS seq_user_id;
    DROP SEQUENCE IF EXISTS seq_account_id;
    DROP SEQUENCE IF EXISTS seq_transfer_id;


    CREATE SEQUENCE seq_user_id
      INCREMENT BY 1
      START WITH 1001
      NO MAXVALUE;

    CREATE SEQUENCE seq_account_id
      INCREMENT BY 1
      START WITH 10
      NO MAXVALUE;

    CREATE SEQUENCE seq_transfer_id
      INCREMENT BY 1
      START WITH 100
      NO MAXVALUE;


    CREATE TABLE public.tebucks_user (
        user_id INT NOT NULL DEFAULT nextval('seq_user_id'),
        username VARCHAR(50) UNIQUE NOT NULL,
        password_hash VARCHAR(200) NOT NULL,
        first_name VARCHAR(50),
        last_name VARCHAR(50),
        email VARCHAR(50),
        role VARCHAR(20),
        CONSTRAINT pk_tebucks_user PRIMARY KEY (user_id),
        CONSTRAINT uq_username UNIQUE (username)
    );

    CREATE TABLE public.account (
        account_id INT NOT NULL DEFAULT nextval('seq_account_id'),
        user_id INT NOT NULL,
        balance VARCHAR(50),
        CONSTRAINT pk_tebucks_account PRIMARY KEY (account_id),
        CONSTRAINT fk_tebucks_account_user FOREIGN KEY (user_id)
            REFERENCES public.tebucks_user (user_id)

    );

    ALTER TABLE public.account OWNER TO postgres;

    CREATE TABLE public.transfers (
        transfer_id INT NOT NULL DEFAULT nextval('seq_transfer_id'),
        transfer_type VARCHAR(10),
        transfer_status VARCHAR(9),
        user_from INT NOT NULL,
        user_to INT NOT NULL,
        amount INT NOT NULL,
        CONSTRAINT pk_tebucks_transfers PRIMARY KEY (transfer_id),
        CONSTRAINT fk_tebucks_transfers_user_from FOREIGN KEY (user_from)
            REFERENCES public.tebucks_user (user_id)
           ,
        CONSTRAINT fk_tebucks_transfers_user_to FOREIGN KEY (user_to)
            REFERENCES public.tebucks_user (user_id)

    );

    ALTER TABLE public.transfers OWNER TO postgres;

    COMMIT;
