package com.recreo.domain.content;

import java.util.List;

public record Paquet(String id, Descripteur descripteur, List<String> lignesDeReferentiel, Source source) {
}
