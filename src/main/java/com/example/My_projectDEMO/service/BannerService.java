package com.example.My_projectDEMO.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.example.My_projectDEMO.model.Banner;
import com.example.My_projectDEMO.repository.BannerRepository;

@Service
public class BannerService {
    //Banner
    @Autowired
    private BannerRepository bannerRepository;
    //Lấy tất cả Banner
    public List<Banner> getAllBanners(){
        return bannerRepository.findAll();
    }
    //lấy Banner theo id
    public Optional<Banner> getBannerById(int id){
        return bannerRepository.findById(id);
    }
    //Lưu Banner
    public Banner saveBanner(Banner banner){
        return bannerRepository.save(banner);
    }
    //xóa banner
    public void deleteBanner(int id){
        bannerRepository.deleteById(id);
    }
    
    //Đếm số lượng banner
    public long countBanners() {
        return bannerRepository.count();
    }
    

}
