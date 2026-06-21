/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author hasan
 */
public class Timer {
    private ClockHand HundredthSecs;
    private ClockHand Seconds;
    
    public Timer() {
        this.HundredthSecs = new ClockHand(100);
        this.Seconds = new ClockHand(60);
    }
    
    public String toString() {
        return Seconds + ":" + HundredthSecs;
    }
    
    public void advance() {
        this.HundredthSecs.advance();
        
        if (this.HundredthSecs.value() == 0) {
            this.Seconds.advance();
        }
    }
    
}
