package com.yousefobeid.dm2_assign1;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Team {

        @PrimaryKey(autoGenerate = true)
        private int id;

        private String name;

        private int numOfCups;

    public Team(String name, int numOfCups) {
        this.name = name;
        this.numOfCups = numOfCups;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumOfCups() {
        return numOfCups;
    }

    public void setNumOfCups(int numOfCups) {
        this.numOfCups = numOfCups;
    }
}

