package com.juanmajt.paginas_vivas.service;

import com.juanmajt.paginas_vivas.domain.Publisher;
import com.juanmajt.paginas_vivas.dto.PublisherInDTO;
import com.juanmajt.paginas_vivas.dto.PublisherOutDTO;
import com.juanmajt.paginas_vivas.exception.PublisherExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.PublisherHasBookException;
import com.juanmajt.paginas_vivas.exception.PublisherNotFoundException;
import com.juanmajt.paginas_vivas.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PublisherService {

    @Autowired
    private PublisherRepository publisherRepository;

    public List<PublisherOutDTO> getAllPublishers(Float ebookRatio, Boolean active, Integer postalCode) {
        List<Publisher> publishers = publisherRepository.findWithFilters(ebookRatio, active, postalCode);
        List<PublisherOutDTO> result = new ArrayList<>();
        for (Publisher publisher : publishers) {
            PublisherOutDTO dto = new PublisherOutDTO();
            dto.setId(publisher.getId());
            dto.setName(publisher.getName());
            dto.setFoundationDate(publisher.getFoundationDate());
            dto.setActive(publisher.getActive());
            dto.setPostalCode(publisher.getPostalCode());
            dto.setEbookRatio(publisher.getEbookRatio());
            dto.setLatitude(publisher.getLatitude());
            dto.setLongitude(publisher.getLongitude());
            result.add(dto);
        }
        return result;
    }

    public PublisherOutDTO getPublisherById(Long publisherId) throws PublisherNotFoundException {
        Publisher publisher = publisherRepository.findById(publisherId)
                .orElseThrow(PublisherNotFoundException::new);
        return toPublisherOutDTO(publisher);
    }

    public PublisherOutDTO addPublisher(PublisherInDTO publisherInDTO) throws PublisherExistsAlreadyException {
        Publisher existingPublisher = publisherRepository.findByName(publisherInDTO.getName());
        if (existingPublisher != null) {
            throw new PublisherExistsAlreadyException();
        }

        Publisher publisher = new Publisher();
        publisher.setName(publisherInDTO.getName());
        publisher.setFoundationDate(publisherInDTO.getFoundationDate());
        publisher.setActive(publisherInDTO.getActive() != null ? publisherInDTO.getActive() : true);
        publisher.setPostalCode(publisherInDTO.getPostalCode());
        publisher.setEbookRatio(publisherInDTO.getEbookRatio());
        publisher.setLatitude(publisherInDTO.getLatitude());
        publisher.setLongitude(publisherInDTO.getLongitude());

        Publisher newPublisher = publisherRepository.save(publisher);

        return toPublisherOutDTO(newPublisher);
    }

    public void deletePublisher(Long publisherId) throws PublisherNotFoundException, PublisherHasBookException {
        Publisher publisher = publisherRepository.findById(publisherId).orElseThrow(PublisherNotFoundException::new);
        if (publisher.getBooks() != null && !publisher.getBooks().isEmpty()) {
            throw new PublisherHasBookException();
        }
        publisherRepository.delete(publisher);
    }

    public PublisherOutDTO updatePublisher(Long publisherId, PublisherInDTO publisherInDTO)
            throws PublisherNotFoundException, PublisherExistsAlreadyException {
        Publisher publisher = publisherRepository.findById(publisherId)
                .orElseThrow(PublisherNotFoundException::new);

        Publisher existingPublisher = publisherRepository.findByName(publisherInDTO.getName());
        if (existingPublisher != null && !existingPublisher.getId().equals(publisherId)) {
            throw new PublisherExistsAlreadyException();
        }

        publisher.setName(publisherInDTO.getName());
        publisher.setFoundationDate(publisherInDTO.getFoundationDate());
        if (publisherInDTO.getActive() != null) {
            publisher.setActive(publisherInDTO.getActive());
        }
        publisher.setPostalCode(publisherInDTO.getPostalCode());
        publisher.setEbookRatio(publisherInDTO.getEbookRatio());
        publisher.setLatitude(publisherInDTO.getLatitude());
        publisher.setLongitude(publisherInDTO.getLongitude());

        Publisher updatedPublisher = publisherRepository.save(publisher);
        return toPublisherOutDTO(updatedPublisher);
    }

    private PublisherOutDTO toPublisherOutDTO(Publisher publisher) {
        PublisherOutDTO publisherOutDTO = new PublisherOutDTO();
        publisherOutDTO.setId(publisher.getId());
        publisherOutDTO.setName(publisher.getName());
        publisherOutDTO.setFoundationDate(publisher.getFoundationDate());
        publisherOutDTO.setActive(publisher.getActive());
        publisherOutDTO.setPostalCode(publisher.getPostalCode());
        publisherOutDTO.setEbookRatio(publisher.getEbookRatio());
        publisherOutDTO.setLatitude(publisher.getLatitude());
        publisherOutDTO.setLongitude(publisher.getLongitude());
        return publisherOutDTO;
    }
}
