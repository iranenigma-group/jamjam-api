package ir.jjiitv.jamjam.dto;

import lombok.Data;


@Data
public class ObjectUpdateDTO {
     String title;
     String videoObject;      // @ManyToOne
     String description;
     String poster;           // scalar
     Integer count;
     Long seasonId;
     Long videoId;         // @OneToOne or @ManyToOne
     java.util.List<Long> subtitleIds; // @OneToMany or @ManyToMany
}

