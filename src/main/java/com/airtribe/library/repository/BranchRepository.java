package com.airtribe.library.repository;

import com.airtribe.library.model.Branch;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class BranchRepository {
    private final Map<String, Branch> branchesById = new ConcurrentHashMap<>();

    public void save(Branch branch) {
        branchesById.put(branch.getBranchId(), branch);
    }

    public Optional<Branch> findById(String branchId) {
        return Optional.ofNullable(branchesById.get(branchId));
    }

    public Collection<Branch> findAll() {
        return branchesById.values();
    }
}
