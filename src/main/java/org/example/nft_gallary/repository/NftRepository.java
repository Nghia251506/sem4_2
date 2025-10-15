package org.example.nft_gallary.repository;

import org.example.nft_gallary.entity.NftEntity;

import java.util.List;

public interface NftRepository {
    NftEntity save(NftEntity nftEntity);
    NftEntity findById(Long id);
    List<NftEntity> findAll();
    boolean delete(Long id);
    void update(Long id, NftEntity nftEntity);
}
