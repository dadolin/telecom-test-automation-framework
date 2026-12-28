-- 1) Müşteriler
CREATE TABLE customers (
    customer_id  NUMBER(10)    PRIMARY KEY,
    full_name    VARCHAR2(100) NOT NULL,
    status       VARCHAR2(10)  NOT NULL CHECK (status IN ('ACTIVE', 'CLOSED'))
);

-- 2) Faturalar: her satır bir müşterinin bir aylık faturası
CREATE TABLE invoices (
    invoice_id    NUMBER(10)   PRIMARY KEY,
    customer_id   NUMBER(10)   NOT NULL REFERENCES customers (customer_id),
    period        VARCHAR2(7)  NOT NULL,
    subtotal      NUMBER(10,2) NOT NULL,
    tax_amount    NUMBER(10,2) NOT NULL,
    total_amount  NUMBER(10,2) NOT NULL
);

-- 3) Fatura kalemleri: faturayı oluşturan tek tek ücretler
CREATE TABLE invoice_items (
    item_id      NUMBER(10)    PRIMARY KEY,
    invoice_id   NUMBER(10)    NOT NULL REFERENCES invoices (invoice_id),
    description  VARCHAR2(100) NOT NULL,
    amount       NUMBER(10,2)  NOT NULL
);