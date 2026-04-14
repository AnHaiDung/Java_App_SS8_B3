package com.demo.ss8_b3.model.dto;

import com.demo.ss8_b3.custom_validate.WithdrawVaild;
import jakarta.validation.constraints.NotNull;

import java.util.Scanner;

public class Withdraw {
    @NotNull(message = "Vui lòng nhập số tiền cần rút")
    @WithdrawVaild
    private Long withdrawAmount;

    public Withdraw() {
    }

    public Withdraw(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
