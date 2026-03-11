package com.statements_topics;

public class SwitchStatementsTest {

    public static void main(String[] args) {

        String browser = "edge";

        switch (browser) {

            case "chrome":
                System.out.println("To launch the chrome browser");
                break;

            case "edge":
                System.out.println("To launch the edge browser");
                break;

            case "firefox":
                System.out.println("To launch the firefox browser");
                break;

            default:
                System.out.println("There is no browser");
                break;
        }
    }
}
