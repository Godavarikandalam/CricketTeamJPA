// Write your code here
package com.example.player.repository;

import com.example.player.model.Player;
import java.util.*;
public interface PlayerRepository{

    ArrayList<Player> getPlayers();
    Player getPlayerById(int playerId);
    Player addPlayers(Player player);
    Player updatePlayers(int playerId,Player player);
    void deletePlayer(int playerId);
}