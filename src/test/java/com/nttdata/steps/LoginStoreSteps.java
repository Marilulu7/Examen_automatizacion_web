package com.nttdata.steps;

import com.nttdata.page.LoginStorePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginStoreSteps {
    private WebDriver driver;

    //constructor
    public LoginStoreSteps(WebDriver driver){

        this.driver = driver;
    }



    /**
     * Escribir el usuario
     * @param usuario el usuario
     */
    public void typeUser(String usuario){

        WebElement userInputElement = driver.findElement(LoginStorePage.userInput);
        userInputElement.sendKeys(usuario);


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginStorePage.loginButton));

    }

    /**
     * Escribir el password
     * @param clave el password del usuario
     */
    public void typePassword(String clave){

        this.driver.findElement(LoginStorePage.passInput).sendKeys(clave);
    }

    /**
     * Hacer click en el botón login
     */
    public void login(){

        this.driver.findElement(LoginStorePage.loginButton).click();
    }

}


