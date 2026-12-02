package modules.model;

public enum ShipStatus {
    ACTIVE("Корабль активен"),
    OVERDRIVE("Режим берсерка"),
    DESTROYED("Корабль разрушен");
    private final String description;
    ShipStatus(String description){
        this.description = description;
    }
    public String getDescription(){
        return description;
    }
}
