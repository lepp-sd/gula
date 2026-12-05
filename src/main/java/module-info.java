/*
 * File: module-info.java
 * Author: Lengyel Péter
 * Copyright: 2026, Lengyel Péter
 * Group: IIE
 * Date: 2026-12-05
 * Github: https://github.com/lepp-sd/
 * Licenc: MIT
 */

module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.example to javafx.fxml;
    exports com.example;
}
