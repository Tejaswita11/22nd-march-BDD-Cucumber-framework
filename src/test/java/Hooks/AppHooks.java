package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class AppHooks
{
    @Before
    public void OpenBrowser()
    {
        System.out.println("--Open Browser--");
    }
    @After
    public void CloseBrowser()
    {
        System.out.println("--Close Browser--");
    }
}
