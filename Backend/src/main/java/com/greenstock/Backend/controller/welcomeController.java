package com.greenstock.Backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class welcomeController {

    @GetMapping
    public String welcome() {
        return "welcome";
    }

    @GetMapping("/items")
    public String items() {
        return "items";
    }

    @GetMapping({"/items/{iditem}","/items/{iditem}/{precio}"})
    @ResponseBody
    public String mostraritem(@PathVariable String iditem
        //, @PathVariable(required= false) String precio
        ) {
        // if (precio != null){
        //             return "Producto: "+iditem + " - $ " + precio;

        // }
        return "Producto: "+iditem ;
    }
}
