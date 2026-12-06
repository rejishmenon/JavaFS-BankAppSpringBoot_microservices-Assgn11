package com.bankapp.withdraw.client;

import com.bankapp.common.dto.AccountDTO;
import com.bankapp.common.dto.BalanceUpdateDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "accounts-service")
public interface AccountClient {

    @GetMapping("/api/accounts/{id}")
    AccountDTO getAccount(@PathVariable("id") Integer id);

    @PutMapping("/api/accounts/{id}/balance")
    AccountDTO updateBalance(@PathVariable("id") Integer id, @RequestBody BalanceUpdateDTO dto);
}
