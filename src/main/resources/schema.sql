-- Tables used by the repositories in org.libmansys.dao.
-- Run once against an empty MySQL database (the tests run it against H2).

CREATE TABLE IF NOT EXISTS books (
    id               INT            NOT NULL,
    title            VARCHAR(255)   NOT NULL,
    price            DECIMAL(10, 2) NOT NULL,
    author           VARCHAR(255),
    isbn             VARCHAR(20),
    publication_date DATE,
    genre            VARCHAR(100),
    isRented         TINYINT        NOT NULL DEFAULT 0,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS cds (
    id               INT            NOT NULL,
    title            VARCHAR(255)   NOT NULL,
    price            DECIMAL(10, 2) NOT NULL,
    artist           VARCHAR(255),
    publication_date DATE,
    genre            VARCHAR(100),
    isRented         TINYINT        NOT NULL DEFAULT 0,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS dvds (
    id           INT            NOT NULL,
    title        VARCHAR(255)   NOT NULL,
    price        DECIMAL(10, 2) NOT NULL,
    director     VARCHAR(255),
    release_date DATE,
    genre        VARCHAR(100),
    isRented     TINYINT        NOT NULL DEFAULT 0,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS rent (
    RentID     INT          NOT NULL AUTO_INCREMENT,
    Type       VARCHAR(10)  NOT NULL,
    ItemID     INT          NOT NULL,
    ItemName   VARCHAR(255) NOT NULL,
    Renter     VARCHAR(255) NOT NULL,
    RentDate   DATE         NOT NULL,
    ReturnDate DATE         NOT NULL,
    PRIMARY KEY (RentID)
);
