package com.user.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hotel {
private long hotelid;
private String hotelname;
private String hotelemail;
private String hotelocation;
private String about;
}