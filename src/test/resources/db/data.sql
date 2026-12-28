INSERT INTO customers VALUES (1, 'Deneme Müşteri A', 'ACTIVE');
INSERT INTO customers VALUES (2, 'Deneme Müşteri B', 'ACTIVE');
INSERT INTO customers VALUES (3, 'Deneme Müşteri C', 'ACTIVE');
INSERT INTO customers VALUES (4, 'Deneme Müşteri D', 'CLOSED');

INSERT INTO invoices VALUES (1001, 1, '2026-11', 300.00, 60.00, 360.00);
INSERT INTO invoices VALUES (1002, 2, '2026-11', 450.00, 90.00, 540.00);
INSERT INTO invoices VALUES (1003, 3, '2026-11', 200.00, 40.00, 240.00);

INSERT INTO invoice_items VALUES (1, 1001, 'Aylık tarife', 250.00);
INSERT INTO invoice_items VALUES (2, 1001, 'Ek internet paketi', 50.00);
INSERT INTO invoice_items VALUES (3, 1002, 'Aylık tarife', 400.00);
INSERT INTO invoice_items VALUES (4, 1002, 'Yurt dışı kullanım', 75.00);
INSERT INTO invoice_items VALUES (5, 1003, 'Aylık tarife', 200.00);
COMMIT;