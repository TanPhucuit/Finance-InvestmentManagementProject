package com.personal.finance.testproject.dao;

import com.personal.finance.testproject.model.Invest;
import java.util.List;

public interface InvestDAO {
    Invest findById(String investId, int userId);
    List<Invest> findByUserId(int userId);
    List<Invest> findByMonth(String month);
    List<Invest> findByUserIdAndMonth(int userId, String month);
    List<Invest> findAll();
} 