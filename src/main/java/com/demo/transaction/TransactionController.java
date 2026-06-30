package com.demo.transaction;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController{
private final TransactionRepo repo;

@PostMapping
public String create(@RequestBody Transaction t){
 if(repo.findByTransactionId(t.getTransactionId()).isPresent())
  return "DUPLICATE";
 t.setStatus("ACCEPTED");
 repo.save(t);
 return "ACCEPTED";
}

@GetMapping("/{id}")
public Object status(@PathVariable String id){
 return repo.findByTransactionId(id).orElse(null);
}
}