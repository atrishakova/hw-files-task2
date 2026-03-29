import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    public static void main(String[] args) {
        GameProgress gameProgress_1 = new GameProgress(94, 10, 2, 254.32);
        GameProgress gameProgress_2 = new GameProgress(95, 11, 3, 255.32);
        GameProgress gameProgress_3 = new GameProgress(96, 12, 4, 256.32);

        String saveGamesDirPath = "/Users/sane4ka/Desktop/Netology/hw-files-task2/savegames";
        File saveGamesDir = new File(saveGamesDirPath);
        if (saveGamesDir.mkdir()) {
            saveGame(saveGamesDirPath + "/gameProgress_1.dat", gameProgress_1);
            saveGame(saveGamesDirPath + "/gameProgress_2.dat", gameProgress_2);
            saveGame(saveGamesDirPath + "/gameProgress_3.dat", gameProgress_3);
        }

        String zipFilePath = saveGamesDirPath + "/zip.zip";
        List<String> filesPaths = Arrays.asList(saveGamesDirPath + "/gameProgress_1.dat", saveGamesDirPath + "/gameProgress_2.dat", saveGamesDirPath + "/gameProgress_3.dat");
        zipFiles(zipFilePath, filesPaths);

        deleteSavedGames(saveGamesDir, "zip.zip");
    }

    public static void saveGame(String filePath, GameProgress gP) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(gP);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static void zipFiles(String zipFilePath, List<String> filesPaths) {
        try (ZipOutputStream zout = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
            filesPaths.forEach(path -> {
                try (FileInputStream fis = new FileInputStream(path)) {
                    ZipEntry entry = new ZipEntry(path);
                    zout.putNextEntry(entry);

                    byte[] buffer = new byte[fis.available()];
                    fis.read(buffer);
                    zout.write(buffer);
                    zout.closeEntry();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            });
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static void deleteSavedGames(File directory, String keepFileName) {
        if (directory.isDirectory()) {
            for (File file : directory.listFiles()) {
                if (file.isFile() && !file.getName().equals(keepFileName)) {
                    if (file.delete()) {
                        System.out.println("Удален: " + file.getName());
                    } else {
                        System.out.println("Не удалось удалить: " + file.getName());
                    }
                }
            }
        } else {
            System.out.println("Указанный путь не является каталогом.");
        }
    }
}
