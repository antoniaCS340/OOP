package model.Board;

import model.Square.*;
import model.card.PlayerColor;

import java.util.ArrayList;

import static model.card.PlayerColor.*;

public class Board {

    public static Square[][] squares;
    //private ArrayList<Square[][]> tiles = new ArrayList<>();

    public Board(){
        for (int i = 0; i < 60; i++){
            for (int j = 0; j < 7; j++){
                squares[i][j] = new Square();
            }
        }
        initializeBoard();
    }


    public void initializeBoard(){

        squares = new Square[61][7];

        squares[0][0] = new SimpleSquare();

        //small yellow square
        squares[1][0] = new StartSlideSquare(YELLOW);
        squares[2][0] = new InternalSlideSquare(YELLOW);
        squares[3][0] = new InternalSlideSquare(YELLOW);
        squares[4][0] = new EndSlideSquare(YELLOW);

        //yellow home
        for (int i = 1; i < 6; i++) {
            squares[2][i] = new SafetyZoneSquare(YELLOW);
        }
        squares[2][6] = new HomeSquare(YELLOW);

        //yellow start
        squares[4][1] = new StartSquare(YELLOW);
        squares[5][1] = new StartSquare(YELLOW);

        for (int i = 5; i <= 8; i++){
            squares[i][0] = new SimpleSquare();
        }
        //big yellow slide
        squares[9][0] = new StartSlideSquare(YELLOW);
        squares[10][0] = new InternalSlideSquare(YELLOW);
        squares[11][0] = new InternalSlideSquare(YELLOW);
        squares[12][0] = new InternalSlideSquare(YELLOW);
        squares[13][0] = new EndSlideSquare(YELLOW);

        squares[14][0] = new SimpleSquare();
        squares[15][0] = new SimpleSquare();

        //small green slide
        squares[16][0] = new StartSlideSquare(GREEN);
        squares[17][0] = new InternalSlideSquare(GREEN);
        squares[18][0] = new InternalSlideSquare(GREEN);
        squares[19][0] = new EndSlideSquare(GREEN);

        for (int i = 20; i <= 24; i++){
            squares[i][0] = new SimpleSquare();
        }

        //big green slide
        squares[25][0] = new StartSlideSquare(GREEN);
        squares[26][0] = new InternalSlideSquare(GREEN);
        squares[27][0] = new InternalSlideSquare(GREEN);
        squares[28][0] = new InternalSlideSquare(GREEN);
        squares[29][0] = new EndSlideSquare(GREEN);

        squares[30][0] = new SimpleSquare();
        squares[31][0] = new SimpleSquare();

        //small red slide
        squares[32][0] = new StartSlideSquare(RED);
        squares[33][0] = new InternalSlideSquare(RED);
        squares[34][0] = new InternalSlideSquare(RED);
        squares[35][0] = new EndSlideSquare(RED);

        //red start
        squares[36][1] = new StartSquare(RED);
        squares[37][1] = new StartSquare(RED);

        //red home
        for (int i = 1; i <= 5 ; i++){
            squares[33][i] = new SafetyZoneSquare(RED);
        }
        squares[33][6] = new HomeSquare(RED);

        for (int i = 36; i <= 39; i++){
            squares[i][0] = new SimpleSquare();
        }

        //big red slide
        squares[40][0] = new StartSlideSquare(RED);
        squares[41][0] = new InternalSlideSquare(RED);
        squares[42][0] = new InternalSlideSquare(RED);
        squares[43][0] = new InternalSlideSquare(RED);
        squares[44][0] = new EndSlideSquare(RED);

        squares[45][0] = new SimpleSquare();
        squares[46][0] = new SimpleSquare();

        //blue small slide
        squares[47][0] = new StartSlideSquare(BLUE);
        squares[48][0] = new InternalSlideSquare(BLUE);
        squares[49][0] = new InternalSlideSquare(BLUE);
        squares[50][0] = new EndSlideSquare(BLUE);

        for (int i = 51; i >= 54; i--){
            squares[i][0] = new SimpleSquare();
        }

        //big blue slide
        squares[55][0] = new StartSlideSquare(BLUE);
        squares[56][0] = new InternalSlideSquare(BLUE);
        squares[57][0] = new InternalSlideSquare(BLUE);
        squares[58][0] = new InternalSlideSquare(BLUE);
        squares[59][0] = new EndSlideSquare(BLUE);

        squares[60][0] = new SimpleSquare();


    }

    public Square getNextSquare(Square currentSquare, int steps){
        int row = -1;
        int col = -1;

        for (int i = 0; i < 60; i++){
            if (squares[i][0].equals(currentSquare)){
                col = i;
                row = 0;
                break;
            }
        }
        for (int i = 1; i < 7; i++){
            if (squares[2][i].equals(currentSquare)){
                row = i;
                col = 2;
                break;
            }
            if (squares[33][i].equals(currentSquare)){
                row = i;
                col = 33;
                break;
            }
        }
        if (row != -1 && col != -1 && row != 0){

            return squares[col][row+steps];
        }
        return null;
    }
}
