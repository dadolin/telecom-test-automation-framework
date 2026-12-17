package com.seda.tests.ui;

import com.seda.framework.base.BaseTest;
import com.seda.framework.pages.HoversPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MouseKeyboardActions extends BaseTest {


    @Test
    public void hoversDemo(){
        getDriver().get("https://the-internet.herokuapp.com/hovers");

        HoversPage hoversPage = new HoversPage(getDriver());
        String kullaniciAdi = hoversPage.getFirstUserName();

        Assert.assertEquals(kullaniciAdi,"name: user1");

    }

    @Test
    public void hovers(){
        getDriver().get("https://the-internet.herokuapp.com/hovers");
        HoversPage hoversPage = new HoversPage(getDriver());
        String user = hoversPage.getUserName(1);;
    }

}
