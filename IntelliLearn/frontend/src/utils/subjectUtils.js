// subjectUtils.js
export const getSubjectNameById = (subjectId, options) => {
    const subject = options.find(item => item.id === subjectId);
    return subject ? subject.subject : 'Unknown Subject';
};
