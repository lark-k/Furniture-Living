import http from '@/utils/httpRequest.js'

export function policy() {
  return new Promise((resolve, reject) => {
    http({
      // url: "http://localhost:7070/oss/policy",
      url: http.adornUrl(`/oss/policy`),
      method: "get",
      params: http.adornParams({})
    }).then(({data}) => {
      resolve(data);
    })
  });
}
