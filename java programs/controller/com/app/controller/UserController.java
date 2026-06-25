package controller.com.app.controller;

import model.Usermodel;
import service.com.app.service.UserService;

public class UserController {
    public static void main(String[] args) {
        UserService service = new UserService();
        System.out.println(service.getUser());

        Usermodel ud =new Usermodel();
        System.out.println(ud.getmodel());
    }
}
