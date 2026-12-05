package com.redzone.model;

public class Game {
    private int maGame;
    private String tenGame;
    private String nhaPhatHanh;
    private String theLoai;
    private String tag;
    private String hinhAnh;

    public Game() {}

    public Game(int maGame, String tenGame, String nhaPhatHanh, String theLoai, String tag, String hinhAnh) {
        this.maGame = maGame;
        this.tenGame = tenGame;
        this.nhaPhatHanh = nhaPhatHanh;
        this.theLoai = theLoai;
        this.tag = tag;
        this.hinhAnh = hinhAnh;
    }

    public int getMaGame() { return maGame; }
    public void setMaGame(int maGame) { this.maGame = maGame; }

    public String getTenGame() { return tenGame; }
    public void setTenGame(String tenGame) { this.tenGame = tenGame; }

    public String getNhaPhatHanh() { return nhaPhatHanh; }
    public void setNhaPhatHanh(String nhaPhatHanh) { this.nhaPhatHanh = nhaPhatHanh; }

    public String getTheLoai() { return theLoai; }
    public void setTheLoai(String theLoai) { this.theLoai = theLoai; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }
}