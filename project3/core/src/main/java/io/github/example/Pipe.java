package io.github.example;

public class Pipe {
    float x, topY, bottomY;
    float width, height;

    Pipe(float x, float gapY, float width, float gapHeight) {
        this.x = x;
        this.width = width;
        this.height = 500;
        this.topY = gapY + gapHeight / 2;
        this.bottomY = gapY - gapHeight / 2;
    }
}
