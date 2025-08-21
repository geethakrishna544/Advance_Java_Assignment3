package com.assign3.service;

import com.assign3.dao.ProductDAO;
import com.assign3.model.Product;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.UUID;

public class ProductService {
    private final ProductDAO dao = new ProductDAO();
    private final File uploadDir;
    private final long maxSingle;
    private final long maxTotal;

    public ProductService(Properties props) {
        String dir = props.getProperty("uploads.dir", "uploads");
        this.uploadDir = new File(dir);
        if (!uploadDir.exists()) uploadDir.mkdirs();
        this.maxSingle = Long.parseLong(props.getProperty("max.single.bytes","1048576"));
        this.maxTotal = Long.parseLong(props.getProperty("max.total.bytes","10485760"));
    }

    public List<Product> listAll() { return dao.listAll(); }

    public long totalBytes() { return dao.totalImageBytes(); }

    public Product addOrUpdate(Product p, File imageFile) throws IOException {
        Objects.requireNonNull(p.getTitle(), "Title required");
        if (imageFile != null) {
            long sz = imageFile.length();
            if (sz > maxSingle) {
                throw new IllegalArgumentException("Single image exceeds limit: " + sz + " > " + maxSingle);
            }
            if (totalBytes() + sz > maxTotal) {
                throw new IllegalArgumentException("Total images would exceed limit: " + (totalBytes()+sz) + " > " + maxTotal);
            }
            String filename = UUID.randomUUID() + "_" + imageFile.getName();
            File dest = new File(uploadDir, filename);
            Files.copy(imageFile.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            p.setImagePath(dest.getAbsolutePath());
            p.setImageSize(dest.length());
        }
        dao.saveOrUpdate(p);
        return p;
    }

    public void delete(Long id) {
        Product existing = dao.find(id);
        if (existing != null && existing.getImagePath()!=null) {
            File f = new File(existing.getImagePath());
            if (f.exists()) FileUtils.deleteQuietly(f);
        }
        dao.delete(id);
    }

    public Product find(Long id) { return dao.find(id); }
}
