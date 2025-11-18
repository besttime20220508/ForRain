package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.AnnouncementType;
import com.tist.domain.enum_package.LogableOperation;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tist_announcement")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class Announcement extends AbstractEntity {

        private static final long serialVersionUID = 1L;

        /** 發布人（單位） */
        @Column(name = "publisher_", length = 64)
        private String publisher;

        /** 標題 */
        @Column(name = "title_")
        private String title;

        /** 發布日期 */
        @Column(name = "date_")
        private LocalDate date;

        /** 類型 */
        @Column(name = "type_")
        @Enumerated(EnumType.STRING)
        private AnnouncementType type;

        /** 結束日期 */
        @Column(name = "effective_end_date_")
        private LocalDate effectiveEndDate;

        /** 內容 */
        @Column(name = "content_", length = 4000)
        private String content;

        /** 附件 */
        @ManyToOne(cascade = CascadeType.ALL)
        @JoinColumn(name = "file_id_", foreignKey = @ForeignKey(name = "fk_file_single_file"))
        private FileAttach file;
}
