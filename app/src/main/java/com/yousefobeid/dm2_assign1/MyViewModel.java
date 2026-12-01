package com.yousefobeid.dm2_assign1;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Update;

import java.util.List;

public class MyViewModel extends AndroidViewModel {
    MyRepository repository;

    public MyViewModel(@NonNull Application application) {
        super(application);
        repository = new MyRepository(application);
    }

    void insertTeam(Team team) {
        repository.insertTeam(team);
    }

    void updateTeam(Team team) {
        repository.updateTeam(team);
    }


    void deleteTeam(Team team) {
        repository.deleteTeam(team);
    }

    LiveData<List<Team>> getAllTeams() {
        return repository.getAllTeams();
    }


    void insertPlayer(Player player) {
        repository.insertPlayer(player);
    }

    @Update
    void updatePlayer(Player player) {
        repository.updatePlayer(player);

    }

    @Delete
    void deletePlayer(Player player) {
        repository.deletePlayer(player);

    }

    LiveData<List<Player>> getAllPlayers() {
        return repository.getAllPlayers();
    }

    LiveData<List<Player>> getPlayersByTeam(int teamId) {
        return repository.getPlayersByTeam(teamId);
    }
}
