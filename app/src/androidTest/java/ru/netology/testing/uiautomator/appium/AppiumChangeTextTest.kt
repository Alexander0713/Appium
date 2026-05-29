package ru.netology.testing.uiautomator.appium

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.openqa.selenium.By
import java.net.URL
import java.time.Duration

class AppiumChangeTextTest {

    private lateinit var driver: AndroidDriver

    @Before
    fun setUp() {
        val options = UiAutomator2Options()
        options.setPlatformName("Android")
        options.setDeviceName("emulator-5554")
        options.setAppPackage("ru.netology.testing.uiautomator")
        options.setAppActivity("ru.netology.testing.uiautomator.MainActivity")
        options.setAutomationName("UiAutomator2")
        options.setNoReset(true)

        driver = AndroidDriver(URL("http://10.0.2.2:4723"), options)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10))
    }

    @After
    fun tearDown() {
        if (::driver.isInitialized) {
            driver.quit()
        }
    }

    @Test
    fun testEmptyString() {
        val userInput = By.id("ru.netology.testing.uiautomator:id/userInput")
        val buttonChange = By.id("ru.netology.testing.uiautomator:id/buttonChange")
        val textToBeChanged = By.id("ru.netology.testing.uiautomator:id/textToBeChanged")

        val originalText = driver.findElement(textToBeChanged).text

        driver.findElement(userInput).clear()
        driver.findElement(userInput).sendKeys("")
        driver.findElement(buttonChange).click()
        
        assertEquals(originalText, driver.findElement(textToBeChanged).text)

        driver.findElement(userInput).clear()
        driver.findElement(userInput).sendKeys("   ")
        driver.findElement(buttonChange).click()
        
        assertEquals(originalText, driver.findElement(textToBeChanged).text)
    }

    @Test
    fun testOpenTextInNewActivity() {
        val customText = "Hello Appium!"

        val userInput = By.id("ru.netology.testing.uiautomator:id/userInput")
        val buttonActivity = By.id("ru.netology.testing.uiautomator:id/buttonActivity")
        val displayedText = By.id("ru.netology.testing.uiautomator:id/text")

        driver.findElement(userInput).clear()
        driver.findElement(userInput).sendKeys(customText)
        driver.findElement(buttonActivity).click()

        Thread.sleep(2000)
        assertEquals(customText, driver.findElement(displayedText).text)
    }
}
