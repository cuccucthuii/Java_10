package BT02;

import java.util.Scanner;

public class PetManagement {
    public static Pet[] arrPet = new Pet[100];
    public static int currentPetId = 0;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        PetManagement pm = new PetManagement();

        do {
            System.out.println("*********************QUẢN LÝ THÚ CƯNG********************");
            System.out.println("1. Hiển thị danh sách thú cưng");
            System.out.println("2. Thêm thú cưng");
            System.out.println("3. Gọi tiếng kêu");
            System.out.println("4. Xóa thú cưng");
            System.out.println("5. Tìm thú cưng theo tên");
            System.out.println("6. Thoát");
            System.out.println("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scan.nextLine());
            switch (choice) {
                case 1:
                    pm.displayData();
                    break;
                case 2:
                    pm.inputData(scan);
                    break;
                case 3:
                    pm.callSould(scan);
                    break;
                case 4:
                    pm.deletePet(scan);
                    break;
                case 5:
                    pm.searchPetByName(scan);
                    break;
                case 6:
                    System.exit(0);
                    break;
                default:
            }
        } while (true);
    }

    public void displayData() {
        if (currentPetId == 0) {
            System.out.println("Chưa có data");
            return;
        }
        for (int i = 0; i < currentPetId; i++) {
            arrPet[i].displayData();
        }
    }

    public void inputData(Scanner scanner) {
        do {
            System.out.println("Ban muon them cho hay them meo: ");
            System.out.println("1. Dog");
            System.out.println("2. Cat");
            System.out.println("3. Exit");
            System.out.println("Lua chon cua ban:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhap vao thong tin chó: ");
                    arrPet[currentPetId] = new Dog();
                    arrPet[currentPetId].inputData(scanner);
                    currentPetId++;
                    break;
                case 2:
                    System.out.println("Nhap vao thong tin mèo: ");
                    arrPet[currentPetId] = new Cat();
                    arrPet[currentPetId].inputData(scanner);
                    currentPetId++;
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Vui long chon 1 - 3");
            }

        } while (true);
    }

    public void callSould(Scanner scanner) {
        for (int i = 0; i < currentPetId; i++) {
            arrPet[i].speak();
        }
    }

    public void deletePet(Scanner scanner) {
        System.out.println("Nhap vao id can xoa: ");
        String idPet = scanner.nextLine();
        int deteleIndex = searchPetByID(idPet);

        if (deteleIndex == -1) {
            System.out.println("Pet khong ton tai");
            return;
        }

        for (int i = deteleIndex ; i < currentPetId ; i++) {
            arrPet[i] = arrPet[i + 1];
        }
        currentPetId--;
        System.out.println("Xoa thanh cong");
    }

    public int searchPetByID(String idPet) {
        for (int i = 0; i < currentPetId; i++) {
            arrPet[i].getPetId().equalsIgnoreCase(idPet);
            return i;
        }
        return -1;
    }

    public void searchPetByName(Scanner scanner) {
        System.out.println("Nhap ten pet can tim: ");
        String namePet = scanner.nextLine();

        for (int i = 0; i < currentPetId; i++) {
            if (arrPet[i].getPetName().toLowerCase().contains(namePet.toLowerCase())) {
                arrPet[i].displayData();
            }else{
                System.err.println("Khong tim thay pet can tim");
            }
        }
    }
}
