package com.dnd.repository;

import com.dnd.entity.Company;

public class CompanyRepository extends GenericRepository<Company, Integer> {
    public CompanyRepository() {
        super(Company.class);
    }
}