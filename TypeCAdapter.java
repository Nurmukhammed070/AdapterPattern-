public class TypeCAdapter implements Charger {
    private final TypeCCharger typeCCharger;

    public TypeCAdapter(TypeCCharger typeCCharger) {
        this.typeCCharger = typeCCharger;
    }

    @Override
    public void chargePhone() {
        typeCCharger.supplyPower();
    }
}