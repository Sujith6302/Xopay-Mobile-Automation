
package com.xopay.hooks;

import com.xopay.driver.DriverFactory;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    @Before
    public void startAppium() throws Exception {

        System.out.println("Starting Appium Driver...");

        DriverFactory.startDriver();
    }

    @After
    public void stopAppium() {

        System.out.println("Stopping Appium Driver...");

        DriverFactory.stopDriver();
    }
}
