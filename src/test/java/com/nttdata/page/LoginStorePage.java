package com.nttdata.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginStorePage {
    //Localizadores de elementos

    public static By userInput = By.id("usuario");
    public static By passInput = By.id("clave");
    public static By loginButton = By.id("login-button");

    public static WebElement iniciarSesion;
}
