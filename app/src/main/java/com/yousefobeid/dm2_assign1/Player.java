package com.yousefobeid.dm2_assign1;

import android.graphics.Bitmap;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(
        foreignKeys = @ForeignKey(
                entity = Team.class,
                parentColumns = "id",
                childColumns = "teamId")
)
public class Player {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private int shirtNum;
    private int teamId;
    private Bitmap photo;
    private Long dateOfBirth;

    public Player(String name, int shirtNum, Bitmap photo, Long dateOfBirth) {
        this.name = name;
        this.shirtNum = shirtNum;
        this.photo = photo;
        this.dateOfBirth = dateOfBirth;
    }

    @Ignore
    public Player(String name, int shirtNum, int teamId, Bitmap photo, Long dateOfBirth) {
        this.name = name;
        this.shirtNum = shirtNum;
        this.teamId = teamId;
        this.photo = photo;
        this.dateOfBirth = dateOfBirth;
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

    public int getShirtNum() {
        return shirtNum;
    }

    public void setShirtNum(int shirtNum) {
        this.shirtNum = shirtNum;
    }


    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public Bitmap getPhoto() {
        return photo;
    }

    public void setPhoto(Bitmap photo) {
        this.photo = photo;
    }

    public Long getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Long dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
