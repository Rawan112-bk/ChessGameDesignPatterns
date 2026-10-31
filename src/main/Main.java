package main;

import facade.ChessGameFacade;

public class Main {

    public static void main(String[] args) {

        ChessGameFacade chessFacade = new ChessGameFacade();

        chessFacade.startGame();
    }
}

