package com.seda.tests.db;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import static org.testng.Assert.assertTrue;


public class InvoiceDbTest {

    private final DatabaseClient db = new DatabaseClient();


    @BeforeClass(alwaysRun = true)
    public void createBillingData() throws SQLException, IOException {
        db.runScript("src/test/resources/db/schema.sql");
        db.runScript("src/test/resources/db/data.sql");
    }

    // TEST 1: Faturadaki ara toplam, kalemlerinin toplamına eşit mi?
    @Test(groups = {"db", "known-bug"})
    public void subtotalMatchesItemsTotal() throws SQLException {
        // """ ... """ : birden çok satıra yayılan metin (text block)
        String sql = """
                SELECT i.invoice_id
                FROM invoices i
                JOIN invoice_items it ON i.invoice_id = it.invoice_id
                GROUP BY i.invoice_id, i.subtotal
                HAVING i.subtotal <> SUM(it.amount)
                """;

        List<Integer> wrongInvoices = db.findIds(sql);

        // Beklenti: hatalı fatura listesi boş olmalı. Değilse numaraları mesajda göster
        assertTrue(wrongInvoices.isEmpty(),
                "Kalem toplamı tutmayan faturalar: " + wrongInvoices);
    }

    // TEST 2: Vergi, ara toplamın %20'si mi?
    @Test(groups = {"db"})
    public void taxIsTwentyPercentOfSubtotal() throws SQLException {
        String sql = """
            SELECT invoice_id
            FROM invoices
            WHERE tax_amount <> ROUND(subtotal * 0.20, 2)
            """;

        List<Integer> wrongInvoices = db.findIds(sql);

        assertTrue(wrongInvoices.isEmpty(),
                "Vergisi yanlış faturalar: " + wrongInvoices);
    }

    // TEST 3: Her aktif müşterinin faturası var mı?
    @Test(groups = {"db"})
    public void everyActiveCustomerHasInvoice() throws SQLException {
        String sql = """
            SELECT c.customer_id
            FROM customers c
            LEFT JOIN invoices i ON c.customer_id = i.customer_id
            WHERE c.status = 'ACTIVE'
              AND i.invoice_id IS NULL
            """;

        List<Integer> customersWithoutInvoice = db.findIds(sql);

        assertTrue(customersWithoutInvoice.isEmpty(),
                "Faturası olmayan aktif müşteriler: " + customersWithoutInvoice);
    }
}