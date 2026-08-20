package com.example.My_projectDEMO.config;

import com.example.My_projectDEMO.model.Color;
import com.example.My_projectDEMO.model.Size;
import com.example.My_projectDEMO.repository.ColorRepository;
import com.example.My_projectDEMO.repository.SizeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ColorSizeDataLoader implements CommandLineRunner {

    @Autowired
    private ColorRepository colorRepository;

    @Autowired
    private SizeRepository sizeRepository;

    @Override
    public void run(String... args) throws Exception {
        loadColors();
        loadSizes();
    }

    private void loadColors() {
        try {
            // Kiểm tra nếu chưa có dữ liệu màu sắc
            if (colorRepository.count() == 0) {
                System.out.println("Loading default colors...");

                colorRepository.save(createColor("C01", "Đen"));
                colorRepository.save(createColor("C02", "Trắng"));
                colorRepository.save(createColor("C03", "Xanh Navy"));
                colorRepository.save(createColor("C04", "Xám"));
                colorRepository.save(createColor("C05", "Be"));
                colorRepository.save(createColor("C06", "Đỏ"));
                colorRepository.save(createColor("C07", "Xanh Denim"));
                colorRepository.save(createColor("C08", "Hồng"));
                colorRepository.save(createColor("C09", "Xanh Lá"));
                colorRepository.save(createColor("C10", "Vàng"));

                System.out.println("Loaded " + colorRepository.count() + " default colors.");
            } else {
                System.out.println("Colors already exist: " + colorRepository.count() + " colors found.");
            }
        } catch (Exception e) {
            System.err.println("Error loading colors: " + e.getMessage());
        }
    }

    private void loadSizes() {
        try {
            // Kiểm tra nếu chưa có dữ liệu kích thước
            if (sizeRepository.count() == 0) {
                System.out.println("Loading default sizes...");

                sizeRepository.save(createSize("S", "Small"));
                sizeRepository.save(createSize("M", "Medium"));
                sizeRepository.save(createSize("L", "Large"));
                sizeRepository.save(createSize("XL", "Extra Large"));
                sizeRepository.save(createSize("XXL", "Double XL"));

                System.out.println("Loaded " + sizeRepository.count() + " default sizes.");
            } else {
                System.out.println("Sizes already exist: " + sizeRepository.count() + " sizes found.");
            }
        } catch (Exception e) {
            System.err.println("Error loading sizes: " + e.getMessage());
        }
    }

    private Color createColor(String idColor, String colorName) {
        Color color = new Color();
        color.setIdColor(idColor);
        color.setColorName(colorName);
        return color;
    }

    private Size createSize(String idSize, String sizeName) {
        Size size = new Size();
        size.setIdSize(idSize);
        size.setSizeName(sizeName);
        return size;
    }
}