package com.example.product.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.product.entity.Member;
import com.example.product.service.MemberService;

import javax.validation.Valid;

@RestController
@RequestMapping("/member")
public class MemberController {

    @Autowired
    MemberService service;

    @PostMapping("/add")
    public Object add(@Valid @RequestBody Member m, BindingResult br) {

        if (br.hasErrors()) {
            return br.getAllErrors().get(0).getDefaultMessage();
        }

        return service.add(m);
    }

    @GetMapping("/all")
    public List<Member> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Object get(@PathVariable int id) {
        Member m = service.getById(id);

        if (m != null) {
            return m;
        }
        return "Member not found";
    }

    @PutMapping("/update/{id}")
    public Object update(@PathVariable int id, @RequestBody Member m) {

        Member existing = service.getById(id);

        if (existing != null) {
            existing.setName(m.getName());
            existing.setEmail(m.getEmail());
            existing.setMobileNo(m.getMobileNo());
            existing.setCity(m.getCity());
            existing.setPassword(m.getPassword());

            return service.add(existing);
        }

        return "Member not found";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return service.delete(id);
    }
    
}