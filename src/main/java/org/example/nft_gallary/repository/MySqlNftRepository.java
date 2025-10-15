package org.example.nft_gallary.repository;

import org.example.nft_gallary.entity.NftEntity;
import org.example.nft_gallary.helper.MySqlHelper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class MySqlNftRepository implements NftRepository {
    @Override
    public NftEntity save(NftEntity nftEntity) {
        String sql = "INSERT INTO nfts (name,description,image_url,price,created_by,category_id,owner_address,status) VALUES (?,?,?,?,?,?,?,?)";
        try(Connection connection = MySqlHelper.getConnection()){
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nftEntity.getName());
            preparedStatement.setString(2, nftEntity.getDescription());
            preparedStatement.setString(3, nftEntity.getImageUrl());
            preparedStatement.setDouble(4, nftEntity.getPrice());
            preparedStatement.setString(5, nftEntity.getCreatedBy());
            preparedStatement.setString(6, nftEntity.getCategory());
            preparedStatement.setString(7, nftEntity.getOwnerAddress());
            preparedStatement.setString(8, nftEntity.getStatus());
            preparedStatement.execute();
        }catch(Exception e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
        return save(nftEntity);
    }

    @Override
    public NftEntity findById(Long id) {
        return null;
    }

    @Override
    public List<NftEntity> findAll() {
        return null;
    }

    @Override
    public boolean delete(Long id) {
        return false;
    }

    @Override
    public void update(Long id, NftEntity nftEntity) {

    }
}
