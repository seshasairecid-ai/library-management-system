package com.airtribe.library.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Branch {
    private final String branchId;
    private String name;
    private final Set<String> inventoryIsbns = new HashSet<>();

    public Branch(String branchId, String name) {
        this.branchId = branchId;
        this.name = name;
    }

    public String getBranchId() { return branchId; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Set<String> getInventoryIsbns() { return inventoryIsbns; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Branch branch)) return false;
        return Objects.equals(branchId, branch.branchId);
    }

    @Override
    public int hashCode() { return Objects.hash(branchId); }
}
