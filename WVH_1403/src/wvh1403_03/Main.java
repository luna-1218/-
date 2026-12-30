package wvh1403_03;

public class Main {
    static class Payment {
        protected int amount;

        public Payment(int amount) {
            this.amount = amount;
        }

        public void pay() {
            System.out.println("결제 금액 : " + amount + "원");
        }
    }
    static class CreditCard extends Payment {

        public CreditCard(int amount) {
            super(amount);
        }

        @Override
        public void pay() {
            System.out.println("신용카드 결제 금액 : " + amount + "원");
        }
    }
    static class KakaoPay extends Payment {

        public KakaoPay(int amount) {
            super(amount);
        }

        @Override
        public void pay() {
            System.out.println("카카오페이 결제 금액 : " + amount + "원");
        }
    }

    public static void main(String[] args) {
        Payment card = new CreditCard(52000);
        Payment kakao = new KakaoPay(37000);

        card.pay();
        kakao.pay();
    }
}
