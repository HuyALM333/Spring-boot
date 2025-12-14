package com.example.My_projectDEMO.service;



import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.model.ProductDetail;
import com.example.My_projectDEMO.model.Size;
import com.example.My_projectDEMO.repository.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ProductExcelService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductDetailRepository productDetailRepository;

    @Autowired
    private ColorRepository colorRepository;

    @Autowired
    private SizeRepository sizeRepository;

    /**
     * Tạo file Excel mẫu để người dùng tải về
     */
    public byte[] generateTemplateExcel() throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Products");

        // Style cho header
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Tạo header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
            "Tên sản phẩm*", "Giá*", "Số lượng*", "Giảm giá (%)", "Lượt xem", 
            "Mô tả", "URL hình ảnh*", "Slug", "SEO Title", "SEO Description",
            "Nổi bật (0/1)", "Trạng thái (0/1)", "Màu sắc (phân cách bằng dấu phẩy)*", 
            "Kích cỡ (phân cách bằng dấu phẩy)*", "Brand ID", "Category ID"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
            sheet.setColumnWidth(i, 4000);
        }

        // Thêm dòng ví dụ
        Row exampleRow = sheet.createRow(1);
        exampleRow.createCell(0).setCellValue("Áo thun cotton");
        exampleRow.createCell(1).setCellValue(150000);
        exampleRow.createCell(2).setCellValue(100);
        exampleRow.createCell(3).setCellValue(10);
        exampleRow.createCell(4).setCellValue(0);
        exampleRow.createCell(5).setCellValue("Áo thun cotton cao cấp, thoáng mát");
        exampleRow.createCell(6).setCellValue("https://example.com/image.jpg");
        exampleRow.createCell(7).setCellValue("ao-thun-cotton");
        exampleRow.createCell(8).setCellValue("Áo thun cotton nam nữ");
        exampleRow.createCell(9).setCellValue("Áo thun cotton chất lượng cao");
        exampleRow.createCell(10).setCellValue(1);
        exampleRow.createCell(11).setCellValue(1);
        exampleRow.createCell(12).setCellValue("Red,White,Black");
        exampleRow.createCell(13).setCellValue("S,M,L,XL");
        exampleRow.createCell(14).setCellValue(1);
        exampleRow.createCell(15).setCellValue(1);

        // Ghi ra ByteArrayOutputStream
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();

        return outputStream.toByteArray();
    }

    /**
     * Export danh sách sản phẩm hiện tại ra Excel
     */
    public byte[] exportProductsToExcel() throws Exception {
        List<Product> products = productRepository.findAll();
        
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Products");

        // Style cho header
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Tạo header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {
            "ID", "Tên sản phẩm", "Giá", "Số lượng", "Giảm giá (%)", "Lượt xem", 
            "Mô tả", "URL hình ảnh", "Slug", "SEO Title", "SEO Description",
            "Nổi bật", "Trạng thái", "Màu sắc", "Kích cỡ", "Brand ID", "Category ID"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
            sheet.setColumnWidth(i, 4000);
        }

        // Điền dữ liệu sản phẩm
        int rowNum = 1;
        for (Product product : products) {
            Row row = sheet.createRow(rowNum++);
            
            row.createCell(0).setCellValue(product.getId());
            row.createCell(1).setCellValue(product.getName());
            row.createCell(2).setCellValue(product.getPrice());
            row.createCell(3).setCellValue(product.getQuantity());
            row.createCell(4).setCellValue(product.getDiscount());
            row.createCell(5).setCellValue(product.getViewCount());
            row.createCell(6).setCellValue(product.getDescription());
            row.createCell(7).setCellValue(product.getDefaultImage());
            row.createCell(8).setCellValue(product.getSlug());
            row.createCell(9).setCellValue(product.getSeoMetaTitle());
            row.createCell(10).setCellValue(product.getSeoMetaDesc());
            row.createCell(11).setCellValue(product.isFeatured() ? 1 : 0);
            row.createCell(12).setCellValue(product.isStatus() ? 1 : 0);
            
            // Lấy màu sắc và size từ ProductDetail
            List<ProductDetail> details = productDetailRepository.findByProductId(product.getId());
            Set<String> colors = new HashSet<>();
            Set<String> sizes = new HashSet<>();
            
            for (ProductDetail detail : details) {
                if (detail.getIdColor() != null) {
                    colors.add(detail.getIdColor());
                }
                if (detail.getIdSize() != null) {
                    sizes.add(detail.getIdSize());
                }
            }
            
            row.createCell(13).setCellValue(String.join(",", colors));
            row.createCell(14).setCellValue(String.join(",", sizes));
            row.createCell(15).setCellValue(product.getBrandId());
            row.createCell(16).setCellValue(product.getCategoryId());
        }

        // Ghi ra ByteArrayOutputStream
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();

        return outputStream.toByteArray();
    }

    /**
     * Import sản phẩm từ file Excel
     */
    public Map<String, Object> importProductsFromExcel(MultipartFile file) throws Exception {
        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        int successCount = 0;
        int errorCount = 0;

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(inputStream)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            
            // Bỏ qua header row (row 0)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                try {
                    // Đọc dữ liệu từ các cột
                    String name = getCellValueAsString(row.getCell(0));
                    if (name == null || name.trim().isEmpty()) {
                        errors.add("Dòng " + (i + 1) + ": Tên sản phẩm không được để trống");
                        errorCount++;
                        continue;
                    }

                    double price = getCellValueAsDouble(row.getCell(1));
                    int stock = (int) getCellValueAsDouble(row.getCell(2));
                    double discount = getCellValueAsDouble(row.getCell(3));
                    int views = (int) getCellValueAsDouble(row.getCell(4));
                    String description = getCellValueAsString(row.getCell(5));
                    String imageUrl = getCellValueAsString(row.getCell(6));
                    String slug = getCellValueAsString(row.getCell(7));
                    String seoTitle = getCellValueAsString(row.getCell(8));
                    String seoDesc = getCellValueAsString(row.getCell(9));
                    int featured = (int) getCellValueAsDouble(row.getCell(10));
                    int active = (int) getCellValueAsDouble(row.getCell(11));
                    String colorsStr = getCellValueAsString(row.getCell(12));
                    String sizesStr = getCellValueAsString(row.getCell(13));
                    int brandId = (int) getCellValueAsDouble(row.getCell(14));
                    int categoryId = (int) getCellValueAsDouble(row.getCell(15));

                    // Tạo Product
                    Product product = new Product();
                    product.setName(name);
                    product.setPrice(price);
                    product.setQuantity(stock);
                    product.setDiscount(discount);
                    product.setViewCount(views);
                    product.setDescription(description);
                    product.setDefaultImage(imageUrl);
                    product.setSlug(slug != null && !slug.isEmpty() ? slug : toSlug(name));
                    product.setSeoMetaTitle(seoTitle);
                    product.setSeoMetaDesc(seoDesc);
                    product.setFeatured(featured == 1);
                    product.setStatus(active == 1);
                    product.setBrandId(brandId > 0 ? brandId : 1);
                    product.setCategoryId(categoryId > 0 ? categoryId : 1);
                    product.setCreatedAt(LocalDateTime.now());

                    // Lưu sản phẩm
                    Product savedProduct = productRepository.save(product);

                    // Tạo ProductDetail cho các màu và size
                    if (colorsStr != null && !colorsStr.isEmpty() && sizesStr != null && !sizesStr.isEmpty()) {
                        String[] colors = colorsStr.split(",");
                        String[] sizes = sizesStr.split(",");

                        for (String colorName : colors) {
                            String trimmedColorName = colorName.trim();
                            // Tìm color theo tên
                            List<com.example.My_projectDEMO.model.Color> foundColors = colorRepository.findByColorNameContainingIgnoreCase(trimmedColorName);
                            String colorId = foundColors.isEmpty() ? trimmedColorName : foundColors.get(0).getIdColor();

                            for (String sizeName : sizes) {
                                String trimmedSizeName = sizeName.trim();
                                // Tìm size theo tên
                                List<Size> foundSizes = sizeRepository.findBySizeNameContainingIgnoreCase(trimmedSizeName);
                                String sizeId = foundSizes.isEmpty() ? trimmedSizeName : foundSizes.get(0).getIdSize();

                                ProductDetail productDetail = new ProductDetail();
                                productDetail.setProductId(savedProduct.getId());
                                productDetail.setIdColor(colorId);
                                productDetail.setIdSize(sizeId);
                                productDetail.setIdStock(stock);
                                productDetail.setPriceDetail(price);

                                productDetailRepository.save(productDetail);
                            }
                        }
                    }

                    successCount++;
                } catch (Exception e) {
                    errors.add("Dòng " + (i + 1) + ": " + e.getMessage());
                    errorCount++;
                }
            }
        }

        result.put("success", successCount);
        result.put("error", errorCount);
        result.put("errors", errors);

        return result;
    }

    /**
     * Chuyển text sang slug
     */
    private String toSlug(String text) {
        if (text == null) return "";
        
        // Xóa dấu tiếng Việt
        String slug = text.toLowerCase()
            .replaceAll("[àáạảãâầấậẩẫăằắặẳẵ]", "a")
            .replaceAll("[èéẹẻẽêềếệểễ]", "e")
            .replaceAll("[ìíịỉĩ]", "i")
            .replaceAll("[òóọỏõôồốộổỗơờớợởỡ]", "o")
            .replaceAll("[ùúụủũưừứựửữ]", "u")
            .replaceAll("[ỳýỵỷỹ]", "y")
            .replaceAll("đ", "d")
            .replaceAll("[^a-z0-9\\s-]", "")
            .replaceAll("\\s+", "-")
            .replaceAll("-+", "-")
            .replaceAll("^-|-$", "");
        
        return slug;
    }

    /**
     * Lấy giá trị cell dưới dạng String
     */
    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }

    /**
     * Lấy giá trị cell dưới dạng Double
     */
    private double getCellValueAsDouble(Cell cell) {
        if (cell == null) return 0;
        
        switch (cell.getCellType()) {
            case NUMERIC:
                return cell.getNumericCellValue();
            case STRING:
                try {
                    return Double.parseDouble(cell.getStringCellValue());
                } catch (NumberFormatException e) {
                    return 0;
                }
            default:
                return 0;
        }
    }
}
