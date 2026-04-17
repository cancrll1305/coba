public class Main {
    public static void main(String[] args) {

        Weapon pedangSakti = new Weapon();
        pedangSakti.name = "Pedang Excalibur";
        pedangSakti.damage = 150;

        Weapon kapakDewa = new Weapon();
        kapakDewa.name = "Kapak Thor";
        kapakDewa.damage = 200;

        Weapon panahApi = new Weapon();
        panahApi.name = "Panah Api";
        panahApi.damage = 120;

        Weapon tombakPetir = new Weapon();
        tombakPetir.name = "Tombak Petir";
        tombakPetir.damage = 180;

        Weapon belatiBayangan = new Weapon();
        belatiBayangan.name = "Belati Bayangan";
        belatiBayangan.damage = 90;

        pedangSakti.showWeapon();
        kapakDewa.showWeapon();
        panahApi.showWeapon();
        tombakPetir.showWeapon();
        belatiBayangan.showWeapon();
    }
}