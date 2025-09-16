package com.example.demo.controller;

@RestController
@RequestMapping("api/v1")
public class DemoController {

    @GetMapping("/remove")
    public ResponseEntity<String> removeFirstAndLast(@RequestParam String input){
        if(input.length()<2){
           return ResponseEntity.badRequest().body("Input must be greater than 2 characters");
        }
        String result = input.length() == 2 ? "" : input.substring(1, input.length() - 1);
        return ResponseEntity.ok(result);
    }

}
