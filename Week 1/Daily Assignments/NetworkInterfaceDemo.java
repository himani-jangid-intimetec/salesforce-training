interface Network {
    void speed();
    void callFacility();
}

class TwoG implements Network {
    @Override
    public void speed() {
        System.out.println("2G Speed: 100 Kbps");
    }

    @Override
    public void callFacility() {
        System.out.println("2G supports voice calls");
    }
}

class ThreeG implements Network {
    @Override
    public void speed() {
        System.out.println("3G Speed: 2 Mbps");
    }

    @Override
    public void callFacility() {
        System.out.println("3G supports video calls");
    }
}

class FourG implements Network {
    @Override
    public void speed() {
        System.out.println("4G Speed: 100 Mbps");
    }

    @Override
    public void callFacility() {
        System.out.println("4G supports HD streaming");
    }
}

class FiveG implements Network {
    @Override
    public void speed() {
        System.out.println("5G Speed: 1 Gbps");
    }

    @Override
    public void callFacility() {
        System.out.println("5G supports ultra-low latency services");
    }
}

public class NetworkInterfaceDemo {
    public static void main(String[] args) {
        Network network;

        System.out.println("--------- 2G Network ---------");
        network = new TwoG();
        network.speed();
        network.callFacility();

        System.out.println();

        System.out.println("--------- 3G Network ---------");
        network = new ThreeG();
        network.speed();
        network.callFacility();

        System.out.println();

        System.out.println("--------- 4G Network ---------");
        network = new FourG();
        network.speed();
        network.callFacility();

        System.out.println();

        System.out.println("--------- 5G Network ---------");
        network = new FiveG();
        network.speed();
        network.callFacility();
    }
}