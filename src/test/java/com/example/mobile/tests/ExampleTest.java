package com.example.mobile.tests;

import com.example.mobile.flows.ExampleFlow;
import com.example.mobile.support.TestHooks;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExampleTest extends TestHooks {
    @Test(description = "Sample cross-platform journey; replace with an app-specific scenario")
    public void exampleJourneyCanStart() {
        Assert.assertTrue(new ExampleFlow(driver()).completeExampleJourney(), "Example screen should be displayed");
    }
}
