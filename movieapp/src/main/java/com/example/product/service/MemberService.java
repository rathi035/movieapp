package com.example.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product.entity.Member;
import com.example.product.repository.MemberRepo;

@Service
public class MemberService {

    @Autowired
    MemberRepo repo;

    public Member add(Member m) {
        return repo.save(m);
    }

    public List<Member> getAll() {
        return repo.findAll();
    }

    public Member getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public String delete(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Member deleted";
        }
        return "Member not found";
    }
}