module com.hershey.m1labb_github {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.hershey.m1labb_github to javafx.fxml;
    exports com.hershey.m1labb_github;
}