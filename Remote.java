
import java.util.Scanner;

class Television {

    public int channel;
    public int volume;
    public boolean turn_on = false;

    // constructor
    public Television(int ch, int vol) {
        channel = ch;
        volume = vol;
        turn_on = false;
    }

    public boolean turnOn() {
        if (!turn_on) {
            turn_on = true;
            return true;
        }
        return false;
    }

    public boolean turnOff() {
        if (turn_on) {
            turn_on = false;
            return true;
        }
        return false;
    }

    public boolean channelUp() {
        if (!turn_on) {
            return false;
        }
        if (channel < 50) {
            channel++;
            return true;
        }
        return false;
    }

    public boolean channelDown() {
        if (!turn_on) {
            return false;
        }
        if (channel > 1) {
            channel--;
            return true;
        }
        return false;
    }

    public boolean volumeUp() {
        if (!turn_on) {
            return false;
        }
        if (volume < 99) {
            volume++;
            return true;
        }
        return false;
    }

    public boolean volumeDown() {
        if (!turn_on) {
            return false;
        }
        if (volume > 0) {
            volume--;
            return true;
        }
        return false;
    }
}

public class Remote {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int CH = sc.nextInt();
        int VOL = sc.nextInt();

        Television tv = new Television(CH, VOL);

        while (true) {
            String cmd = sc.next();
            if (cmd.equals("stop")) {
                break;
            }

            if (cmd.equals("turn_on")) {
                if (tv.turnOn()) {
                    System.out.println("tv has been turned on");
                }
            } else if (cmd.equals("turn_off")) {
                if (tv.turnOff()) {
                    System.out.println("tv has been turned off");
                }
            } else if (cmd.equals("channel_up")) {
                if (tv.turn_on) {
                    if (tv.channelUp()) {
                        System.out.println("the channel is " + tv.channel);
                    } else {
                        System.out.println("cannot change channel");
                    }
                }
            } else if (cmd.equals("channel_down")) {
                if (tv.turn_on) {
                    if (tv.channelDown()) {
                        System.out.println("the channel is " + tv.channel);
                    } else {
                        System.out.println("cannot change channel");
                    }
                }
            } else if (cmd.equals("volume_up")) {
                if (tv.turn_on) {
                    if (tv.volumeUp()) {
                        System.out.println("the volume level is " + tv.volume);
                    } else {
                        System.out.println("cannot change volume");
                    }
                }
            } else if (cmd.equals("volume_down")) {
                if (tv.turn_on) {
                    if (tv.volumeDown()) {
                        System.out.println("the volume level is " + tv.volume);
                    } else {
                        System.out.println("cannot change volume");
                    }
                }
            }
        }
    }
}
